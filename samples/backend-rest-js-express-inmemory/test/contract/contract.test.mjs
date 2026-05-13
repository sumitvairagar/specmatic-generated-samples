import { test } from "@jest/globals";
import specmatic from "specmatic";
import http from "node:http";

const PORT = 8080;
let server;

// Start app
const app = (await import("../../src/app.js")).default || require("../../src/app.js");
server = http.createServer(app);
await new Promise((resolve) => server.listen(PORT, "0.0.0.0", resolve));
console.log(`Test server started on port ${PORT}`);

// Run Specmatic contract tests
await specmatic.testWithApiCoverage(app);
specmatic.showTestResults(test);

// Stop app
await new Promise((resolve) => server.close(resolve));
console.log("Test server stopped");
