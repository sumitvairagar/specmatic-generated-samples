const { Router } = require("express");
const multer = require("multer");
const products = require("../db/products");

const router = Router();
const upload = multer({ storage: multer.memoryStorage() });

// GET /products
router.get("/", (req, res) => {
  const { type } = req.query;
  res.json(products.getAll(type));
});

// POST /products
router.post("/", (req, res) => {
  const { name, type, inventory } = req.body;
  const id = products.create(name, type, inventory);
  res.json({ id });
});

// GET /products/:id
router.get("/:id", (req, res) => {
  const product = products.getById(Number(req.params.id));
  if (!product) {
    return res.status(404).json({
      timestamp: new Date().toISOString(),
      status: 404,
      error: "Not Found",
      message: `Product with id ${req.params.id} not found`,
    });
  }
  res.json(product);
});

// POST /products/:id (update)
router.post("/:id", (req, res) => {
  const id = Number(req.params.id);
  const ok = products.update(id, req.body);
  if (!ok) {
    return res.status(404).json({
      timestamp: new Date().toISOString(),
      status: 404,
      error: "Not Found",
      message: `Product with id ${id} not found`,
    });
  }
  res.type("text/plain").send("success");
});

// DELETE /products/:id
router.delete("/:id", (req, res) => {
  products.remove(Number(req.params.id));
  res.type("text/plain").send("success");
});

// PUT /products/:id/image
router.put("/:id/image", upload.single("image"), (req, res) => {
  const id = Number(req.params.id);
  res.json({ message: "Product image updated successfully", productId: id });
});

module.exports = router;
