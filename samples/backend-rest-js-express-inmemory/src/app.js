const express = require("express");
const productsController = require("./controllers/products");
const ordersController = require("./controllers/orders");

const app = express();
app.use(express.json());

app.use("/products", productsController);
app.use("/orders", ordersController);

module.exports = app;
