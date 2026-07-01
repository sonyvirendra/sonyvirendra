import express from 'express';
import fs from 'fs';
import path from 'path';
import { fileURLToPath } from 'url';

const app = express();
const PORT = process.env.PORT || 3000;

// Required for ES Modules
const __filename = fileURLToPath(import.meta.url);
const __dirname = path.dirname(__filename);

app.use(express.static('webapp'))

// Home Endpoint
app.get('/', (req, res) => {
    res.send('Hello World');
});

// Home Endpoint
app.get('/employees', (req, res) => {
    res.send('Hello Employess');
});



// Start Server
app.listen(PORT, () => {
    console.log(`Server is running on http://localhost:${PORT}`);
});
