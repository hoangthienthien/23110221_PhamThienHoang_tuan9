const API_URL = "/graphql";

async function graphqlFetch(query, variables = {}) {
const response = await fetch(API_URL, {
method: "POST",
headers: { "Content-Type": "application/json" },
body: JSON.stringify({ query, variables })
});
return response.json();
}

// ================== QUERY ==================
async function loadProducts() {
const query = `
query {
productsSortedByPriceAsc {
id title price quantity
category { name }
user { fullname }
}
}`;
const data = await graphqlFetch(query);
renderTable("Danh sách sản phẩm (giá ↑)", data.data.productsSortedByPriceAsc);
}

async function loadProductsByCategory(categoryId) {
const query = `
query($id: ID!) {
productsByCategory(categoryId: $id) {
id title price
}
}`;
const data = await graphqlFetch(query, { id: categoryId });
renderTable(`Sản phẩm theo Category ${categoryId}`, data.data.productsByCategory);
}

async function loadUsers() {
const query = `
query {
users { id fullname email phone }
}`;
const data = await graphqlFetch(query);
renderTable("Danh sách Users", data.data.users);
}

async function loadCategories() {
const query = `
query {
categories { id name images }
}`;
const data = await graphqlFetch(query);
renderTable("Danh sách Categories", data.data.categories);
}

// ================== MUTATION ==================
async function createProduct(event) {
event.preventDefault();

const title = document.getElementById("title").value;
const quantity = parseInt(document.getElementById("quantity").value);
const desc = document.getElementById("desc").value;
const price = parseFloat(document.getElementById("price").value);
const userId = parseInt(document.getElementById("userId").value);
const categoryId = parseInt(document.getElementById("categoryId").value);

const mutation = `
mutation($title: String!, $quantity: Int!, $desc: String, $price: Float!, $userId: ID!, $categoryId: ID!) {
createProduct(title: $title, quantity: $quantity, desc: $desc, price: $price, userId: $userId, categoryId: $categoryId) {
id title price
}
}`;

const data = await graphqlFetch(mutation, { title, quantity, desc, price, userId, categoryId });

document.getElementById("mutationResult").innerHTML =
`<div class="alert alert-success">✅ Đã thêm sản phẩm: ${data.data.createProduct.title} (ID: ${data.data.createProduct.id})</div>`;

document.getElementById("productForm").reset();
}

// ================== RENDER ==================
function renderTable(title, items) {
const container = document.getElementById("result");

if (!items || items.length === 0) {
container.innerHTML = `<div class="alert alert-warning">⚠️ Không có dữ liệu</div>`;
return;
}

let html = `<h4 class="mb-3">${title}</h4>`;
html += `<table class="table table-bordered table-hover"><thead><tr>`;

// Lấy keys để làm header
Object.keys(items[0]).forEach(key => {
html += `<th>${key}</th>`;
});
html += `</tr></thead><tbody>`;

items.forEach(item => {
html += "<tr>";
Object.values(item).forEach(value => {
if (typeof value === "object" && value !== null) {
html += `<td>${JSON.stringify(value)}</td>`;
} else {
html += `<td>${value}</td>`;
}
});
html += "</tr>";
});

html += "</tbody></table>";
container.innerHTML = html;
}
