const orders = new Map();
let nextId = 100;

function seed() {
  orders.clear();
  orders.set(10, { id: 10, productid: 10, count: 2, status: "pending" });
  orders.set(20, { id: 20, productid: 10, count: 1, status: "pending" });
  nextId = 100;
}

seed();

module.exports = {
  getById: (id) => orders.get(id) || null,
  getAll: (productid, status) => {
    let all = [...orders.values()];
    if (productid) all = all.filter((o) => o.productid === productid);
    if (status) all = all.filter((o) => o.status === status);
    return all;
  },
  create: (productid, count, status) => {
    const id = nextId++;
    orders.set(id, { id, productid, count, status });
    return id;
  },
  update: (id, data) => {
    if (!orders.has(id)) return false;
    orders.set(id, { ...orders.get(id), ...data });
    return true;
  },
  remove: (id) => orders.delete(id),
  seed,
};
