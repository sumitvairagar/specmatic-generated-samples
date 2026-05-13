const products = new Map();
let nextId = 100;

function seed() {
  products.clear();
  products.set(10, { id: 10, name: "XYZ Phone", type: "gadget", inventory: 10 });
  products.set(20, { id: 20, name: "Gemini", type: "other", inventory: 10 });
  nextId = 100;
}

seed();

module.exports = {
  getById: (id) => products.get(id) || null,
  getAll: (type) => {
    const all = [...products.values()];
    return type ? all.filter((p) => p.type === type) : all;
  },
  create: (name, type, inventory) => {
    const id = nextId++;
    products.set(id, { id, name, type, inventory });
    return id;
  },
  update: (id, data) => {
    if (!products.has(id)) return false;
    products.set(id, { ...products.get(id), ...data });
    return true;
  },
  remove: (id) => products.delete(id),
  seed,
};
