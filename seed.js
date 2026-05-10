const token = "eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJhZG1pbkBjYW50ZWVuLmNvbSIsImlhdCI6MTc3ODQxMjY3OCwiZXhwIjoxNzc4NDk5MDc4fQ.kuKJsX2Sypbl6zHGad92ULOGvF1En-TsBzDxUm2hBks";
const baseUrl = "http://localhost:8080/api/menu/1";

const items = [
    { name: "Idly", price: 20.0, category: "Breakfast", availableQuantity: 50, available: true },
    { name: "Vada", price: 15.0, category: "Breakfast", availableQuantity: 40, available: true },
    { name: "Dosa", price: 40.0, category: "Breakfast", availableQuantity: 30, available: true },
    { name: "Upma", price: 25.0, category: "Breakfast", availableQuantity: 35, available: true },
    { name: "Poha", price: 20.0, category: "Breakfast", availableQuantity: 30, available: true },
    { name: "Samosa", price: 15.0, category: "Snacks", availableQuantity: 50, available: true },
    { name: "Bread Pakoda", price: 20.0, category: "Snacks", availableQuantity: 40, available: true },
    { name: "Puff", price: 25.0, category: "Snacks", availableQuantity: 30, available: true },
    { name: "Fried Rice", price: 60.0, category: "Chinese", availableQuantity: 25, available: true },
    { name: "Noodles", price: 55.0, category: "Chinese", availableQuantity: 25, available: true },
    { name: "Manchuria", price: 70.0, category: "Chinese", availableQuantity: 20, available: true },
    { name: "Veg Biryani", price: 80.0, category: "Biryani", availableQuantity: 20, available: true },
    { name: "Egg Biryani", price: 90.0, category: "Biryani", availableQuantity: 20, available: true },
    { name: "Chicken Biryani", price: 120.0, category: "Biryani", availableQuantity: 15, available: true },
    { name: "Tea", price: 10.0, category: "Drinks", availableQuantity: 100, available: true },
    { name: "Coffee", price: 15.0, category: "Drinks", availableQuantity: 100, available: true },
    { name: "Juice", price: 30.0, category: "Drinks", availableQuantity: 50, available: true },
    { name: "Lassi", price: 35.0, category: "Drinks", availableQuantity: 40, available: true }
];

async function seedMenu() {
    console.log("Starting menu seeding...");
    for (const item of items) {
        try {
            const response = await fetch(baseUrl, {
                method: "POST",
                headers: {
                    "Content-Type": "application/json",
                    "Authorization": `Bearer ${token}`
                },
                body: JSON.stringify(item)
            });
            const data = await response.json();
            console.log(`✅ Added: ${data.name} - ₹${data.price} (${data.category})`);
        } catch (error) {
            console.error(`❌ Failed to add ${item.name}:`, error.message);
        }
    }
    console.log("✅ Menu seeding complete!");
}

seedMenu();