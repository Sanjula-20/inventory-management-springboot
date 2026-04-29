// =============================================
//   INVENTORY & STOCK MANAGEMENT - app.js
//   All 13 original console operations via REST
// =============================================

const API = '/api';

// ==================== NAVIGATION ====================
function showSection(id) {
    document.querySelectorAll('.section').forEach(s => s.classList.remove('active'));
    document.querySelectorAll('.nav-btn').forEach(b => b.classList.remove('active'));

    document.getElementById(id).classList.add('active');
    event.currentTarget.classList.add('active');

    // Auto-load data when switching tabs
    if (id === 'categories')   loadCategories();
    if (id === 'products')     { loadProducts(); loadCategoryDropdown(); }
    if (id === 'transactions') loadTransactions();
    if (id === 'alerts')       loadLowStock();
    if (id === 'customers')    loadCustomers();
    if (id === 'suppliers')    loadSuppliers();
}

// ==================== TOAST ====================
function showToast(msg, type = 'success') {
    const t = document.getElementById('toast');
    t.textContent = msg;
    t.className = `toast ${type}`;
    setTimeout(() => t.className = 'toast hidden', 3200);
}

// ==================== GENERIC FETCH ====================
async function apiFetch(url, options = {}) {
    const res = await fetch(API + url, {
        headers: { 'Content-Type': 'application/json' },
        ...options
    });
    const data = await res.json();
    if (!res.ok) throw new Error(data.error || 'Request failed');
    return data;
}

// ==================== OPTION 1: ADD CATEGORY ====================
async function addCategory() {
    const name = document.getElementById('catName').value.trim();
    if (!name) { showToast('Enter a category name', 'error'); return; }

    try {
        const cat = await apiFetch('/categories', {
            method: 'POST',
            body: JSON.stringify({ name })
        });
        showToast(`Category "${cat.name}" added!`);
        document.getElementById('catName').value = '';
        loadCategories();
        loadCategoryDropdown();
    } catch (e) {
        showToast(e.message, 'error');
    }
}

// ==================== OPTION 2: DISPLAY CATEGORIES ====================
async function loadCategories() {
    try {
        const cats = await apiFetch('/categories');
        const tbody = document.getElementById('catTableBody');
        if (!cats.length) {
            tbody.innerHTML = '<tr><td colspan="2" class="empty">No categories yet</td></tr>';
            return;
        }
        tbody.innerHTML = cats.map((c, i) =>
            `<tr><td>${i + 1}</td><td>${c.name}</td></tr>`
        ).join('');
    } catch (e) {
        showToast('Failed to load categories', 'error');
    }
}

async function loadCategoryDropdown() {
    try {
        const cats = await apiFetch('/categories');
        const sel = document.getElementById('prodCategory');
        sel.innerHTML = '<option value="">-- Select Category --</option>' +
            cats.map(c => `<option value="${c.name}">${c.name}</option>`).join('');
    } catch (e) { /* silently ignore */ }
}

// ==================== OPTION 3: ADD PRODUCT ====================
async function addProduct() {
    const name     = document.getElementById('prodName').value.trim();
    const category = document.getElementById('prodCategory').value;
    const price    = document.getElementById('prodPrice').value;
    const quantity = document.getElementById('prodQty').value;

    if (!name || !category || !price || !quantity) {
        showToast('Fill in all product fields', 'error');
        return;
    }

    try {
        const p = await apiFetch('/products', {
            method: 'POST',
            body: JSON.stringify({ name, category, price: parseFloat(price), quantity: parseInt(quantity) })
        });
        showToast(`Product added! ID = ${p.productId}`);
        document.getElementById('prodName').value = '';
        document.getElementById('prodPrice').value = '';
        document.getElementById('prodQty').value = '';
        document.getElementById('prodCategory').value = '';
        loadProducts();
    } catch (e) {
        showToast(e.message, 'error');
    }
}

// ==================== OPTION 4: DISPLAY PRODUCTS ====================
async function loadProducts() {
    try {
        const prods = await apiFetch('/products');
        const tbody = document.getElementById('prodTableBody');
        if (!prods.length) {
            tbody.innerHTML = '<tr><td colspan="8" class="empty">No products yet</td></tr>';
            return;
        }
        tbody.innerHTML = prods.map(p => `
            <tr>
                <td><strong>${p.productId}</strong></td>
                <td>${p.name}</td>
                <td>${p.category}</td>
                <td>₹${p.price.toFixed(2)}</td>
                <td>${p.quantity}</td>
                <td><span class="status-${p.status.toLowerCase()}">${p.status}</span></td>
                <td>${p.createdBy}</td>
                <td>${p.updatedAt ? new Date(p.updatedAt).toLocaleString('en-IN') : '-'}</td>
            </tr>
        `).join('');
    } catch (e) {
        showToast('Failed to load products', 'error');
    }
}

// ==================== OPTION 5: PURCHASE STOCK ====================
async function purchaseStock() {
    const id  = document.getElementById('purchaseId').value.trim();
    const qty = document.getElementById('purchaseQty').value;
    const resultBox = document.getElementById('purchaseResult');

    if (!id || !qty) { showToast('Enter Product ID and Quantity', 'error'); return; }

    try {
        const res = await apiFetch(`/products/${id}/purchase`, {
            method: 'POST',
            body: JSON.stringify({ quantity: parseInt(qty) })
        });
        showToast('Stock updated successfully!');
        document.getElementById('purchaseId').value = '';
        document.getElementById('purchaseQty').value = '';
        showResult(resultBox, `✅ ${res.message}<br/>
            Product: <b>${res.product.name}</b> | New Qty: <b>${res.product.quantity}</b>`, false);
    } catch (e) {
        showResult(resultBox, '❌ ' + e.message, true);
        showToast(e.message, 'error');
    }
}

// ==================== OPTION 6: SELL PRODUCT ====================
async function sellProduct() {
    const id  = document.getElementById('sellId').value.trim();
    const qty = document.getElementById('sellQty').value;
    const resultBox = document.getElementById('sellResult');

    if (!id || !qty) { showToast('Enter Product ID and Quantity', 'error'); return; }

    try {
        const res = await apiFetch(`/products/${id}/sell`, {
            method: 'POST',
            body: JSON.stringify({ quantity: parseInt(qty) })
        });
        showToast('Sale completed!');
        document.getElementById('sellId').value = '';
        document.getElementById('sellQty').value = '';
        showResult(resultBox, `✅ ${res.message}<br/>
            Product: <b>${res.product.name}</b> | Remaining Qty: <b>${res.product.quantity}</b>`, false);
    } catch (e) {
        showResult(resultBox, '❌ ' + e.message, true);
        showToast(e.message, 'error');
    }
}

// ==================== OPTION 7: VIEW TRANSACTIONS ====================
async function loadTransactions() {
    try {
        const txns = await apiFetch('/transactions');
        const tbody = document.getElementById('txnTableBody');
        if (!txns.length) {
            tbody.innerHTML = '<tr><td colspan="5" class="empty">No transactions yet</td></tr>';
            return;
        }
        tbody.innerHTML = txns.map((t, i) => `
            <tr>
                <td>${i + 1}</td>
                <td><span class="type-${t.type.toLowerCase()}">${t.type}</span></td>
                <td>${t.productName}</td>
                <td>${t.quantity}</td>
                <td>${t.transactionDate ? new Date(t.transactionDate).toLocaleString('en-IN') : '-'}</td>
            </tr>
        `).join('');
    } catch (e) {
        showToast('Failed to load transactions', 'error');
    }
}

// ==================== OPTION 8: SEARCH PRODUCT ====================
async function searchProduct() {
    const name = document.getElementById('searchName').value.trim();
    const resultBox = document.getElementById('searchResult');

    if (!name) { showToast('Enter a product name to search', 'error'); return; }

    try {
        const prods = await apiFetch(`/products/search?name=${encodeURIComponent(name)}`);
        if (!prods.length) {
            showResult(resultBox, '❌ No product found with that name.', true);
            return;
        }
        const html = prods.map(p =>
            `<div style="margin-bottom:6px;">
                <b>${p.productId}</b> — ${p.name} | ${p.category} |
                ₹${p.price.toFixed(2)} | Qty: ${p.quantity} |
                <span class="status-${p.status.toLowerCase()}">${p.status}</span>
             </div>`
        ).join('');
        showResult(resultBox, html, false);
    } catch (e) {
        showResult(resultBox, '❌ ' + e.message, true);
        showToast(e.message, 'error');
    }
}

// ==================== OPTION 9: UPDATE PRICE ====================
async function updatePrice() {
    const id    = document.getElementById('priceId').value.trim();
    const price = document.getElementById('newPrice').value;

    if (!id || !price) { showToast('Enter Product ID and new price', 'error'); return; }

    try {
        const res = await apiFetch(`/products/${id}/price`, {
            method: 'PUT',
            body: JSON.stringify({ price: parseFloat(price) })
        });
        showToast(`Price updated for ${res.product.name}!`);
        document.getElementById('priceId').value = '';
        document.getElementById('newPrice').value = '';
        loadProducts();
    } catch (e) {
        showToast(e.message, 'error');
    }
}

// ==================== OPTION 10: DEACTIVATE PRODUCT ====================
async function deactivateProduct() {
    const id = document.getElementById('deactivateId').value.trim();
    if (!id) { showToast('Enter a Product ID', 'error'); return; }

    if (!confirm(`Are you sure you want to deactivate product ${id}?`)) return;

    try {
        const res = await apiFetch(`/products/${id}/deactivate`, { method: 'PUT' });
        showToast(`Product ${id} set to INACTIVE`);
        document.getElementById('deactivateId').value = '';
        loadProducts();
    } catch (e) {
        showToast(e.message, 'error');
    }
}

// ==================== OPTION 11: LOW STOCK ALERT ====================
async function loadLowStock() {
    try {
        const prods = await apiFetch('/products/low-stock');
        const tbody = document.getElementById('lowStockTableBody');
        if (!prods.length) {
            tbody.innerHTML = '<tr><td colspan="6" class="empty">✅ No low-stock products</td></tr>';
            return;
        }
        tbody.innerHTML = prods.map(p => `
            <tr style="background:#fff7ed">
                <td><strong>${p.productId}</strong></td>
                <td>${p.name}</td>
                <td>${p.category}</td>
                <td>₹${p.price.toFixed(2)}</td>
                <td style="color:#dc2626;font-weight:700;">${p.quantity}</td>
                <td><span class="status-active">ACTIVE</span></td>
            </tr>
        `).join('');
        showToast(`${prods.length} low-stock product(s) found!`, 'info');
    } catch (e) {
        showToast('Failed to load low stock', 'error');
    }
}

// ==================== OPTION 12: INVENTORY VALUE ====================
async function loadInventoryValue() {
    try {
        const res = await apiFetch('/inventory/value');
        const value = res.totalInventoryValue;
        document.getElementById('valueAmount').textContent =
            '₹' + value.toLocaleString('en-IN', { minimumFractionDigits: 2, maximumFractionDigits: 2 });
        document.getElementById('valueDisplay').classList.remove('hidden');
        showToast(`Total Inventory Value = ₹${value.toFixed(2)}`, 'info');
    } catch (e) {
        showToast('Failed to calculate inventory value', 'error');
    }
}

// ==================== CUSTOMERS ====================
async function addCustomer() {
    const name = document.getElementById('custName').value.trim();
    if (!name) { showToast('Enter a customer name', 'error'); return; }
    try {
        const c = await apiFetch('/customers', {
            method: 'POST',
            body: JSON.stringify({ name })
        });
        showToast(`Customer "${c.name}" added!`);
        document.getElementById('custName').value = '';
        loadCustomers();
    } catch (e) {
        showToast(e.message, 'error');
    }
}

async function loadCustomers() {
    try {
        const custs = await apiFetch('/customers');
        const tbody = document.getElementById('custTableBody');
        if (!custs.length) {
            tbody.innerHTML = '<tr><td colspan="2" class="empty">No customers yet</td></tr>';
            return;
        }
        tbody.innerHTML = custs.map((c, i) => `<tr><td>${i + 1}</td><td>${c.name}</td></tr>`).join('');
    } catch (e) { /* ignore */ }
}

// ==================== SUPPLIERS ====================
async function addSupplier() {
    const name = document.getElementById('suppName').value.trim();
    if (!name) { showToast('Enter a supplier name', 'error'); return; }
    try {
        const s = await apiFetch('/suppliers', {
            method: 'POST',
            body: JSON.stringify({ name })
        });
        showToast(`Supplier "${s.name}" added!`);
        document.getElementById('suppName').value = '';
        loadSuppliers();
    } catch (e) {
        showToast(e.message, 'error');
    }
}

async function loadSuppliers() {
    try {
        const supps = await apiFetch('/suppliers');
        const tbody = document.getElementById('suppTableBody');
        if (!supps.length) {
            tbody.innerHTML = '<tr><td colspan="2" class="empty">No suppliers yet</td></tr>';
            return;
        }
        tbody.innerHTML = supps.map((s, i) => `<tr><td>${i + 1}</td><td>${s.name}</td></tr>`).join('');
    } catch (e) { /* ignore */ }
}

// ==================== HELPER ====================
function showResult(el, html, isError) {
    el.innerHTML = html;
    el.className = `result-box${isError ? ' error' : ''}`;
}

// ==================== INIT ====================
document.addEventListener('DOMContentLoaded', () => {
    loadCategories();
    loadCategoryDropdown();
});
