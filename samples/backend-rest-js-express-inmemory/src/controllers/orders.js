const { Router } = require("express");
const orders = require("../db/orders");

const router = Router();

// GET /orders
router.get("/", (req, res) => {
  const productid = req.query.productid ? Number(req.query.productid) : undefined;
  const { status } = req.query;
  res.json(orders.getAll(productid, status));
});

// POST /orders
router.post("/", (req, res) => {
  const { productid, count, status } = req.body;
  const id = orders.create(productid, count, status || "pending");
  res.json({ id });
});

// GET /orders/:id
router.get("/:id", (req, res) => {
  const order = orders.getById(Number(req.params.id));
  if (!order) {
    return res.status(404).json({
      timestamp: new Date().toISOString(),
      status: 404,
      error: "Not Found",
      message: `Order with id ${req.params.id} not found`,
    });
  }
  res.json(order);
});

// POST /orders/:id (update)
router.post("/:id", (req, res) => {
  const id = Number(req.params.id);
  const ok = orders.update(id, req.body);
  if (!ok) {
    return res.status(404).json({
      timestamp: new Date().toISOString(),
      status: 404,
      error: "Not Found",
      message: `Order with id ${id} not found`,
    });
  }
  res.type("text/plain").send("success");
});

// DELETE /orders/:id
router.delete("/:id", (req, res) => {
  orders.remove(Number(req.params.id));
  res.type("text/plain").send("success");
});

module.exports = router;
