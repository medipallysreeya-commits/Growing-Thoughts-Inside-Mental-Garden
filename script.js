document.addEventListener("DOMContentLoaded", function() {

    // ================= SURVEY PAGE =================
    const suggestButton = document.getElementById('suggestBtn');

    if (suggestButton) {
        suggestButton.addEventListener('click', function() {
            const name = document.getElementById('userName').value;
            const problem = document.getElementById('userProblem').value;
            const resultBox = document.getElementById('resultBox');

            const advice = {
                'Stress': {
                    tip: "Try 20 minutes of light cardio or yoga to lower cortisol levels.",
                    diet: "Reduce caffeine and try herbal teas like Chamomile.",
                    medical: "If stress is chronic, consult a therapist."
                },
                'Anxiety': {
                    tip: "Practice the 5-4-3-2-1 grounding technique daily.",
                    diet: "Maintain stable blood sugar with proteins and whole grains.",
                    medical: "Consult a doctor for proper guidance."
                },
                'Overthinking': {
                    tip: "Write thoughts down for 10 minutes.",
                    diet: "Eat omega-3 rich foods.",
                    medical: "CBT therapy may help."
                },
                'Burnout': {
                    tip: "Take complete rest for 24 hours.",
                    diet: "Magnesium-rich foods help relaxation.",
                    medical: "Check vitamin levels with a doctor."
                }
            };

            if (name.trim() === "") {
                alert("Please enter your name first!");
            } else {
                const selected = advice[problem];
                document.getElementById('resultTitle').innerText = "Personalized Plan for " + name;
                document.getElementById('resultText').innerHTML = `
                    <strong>Exercise & Habits:</strong> ${selected.tip}<br><br>
                    <strong>Eating Habits:</strong> ${selected.diet}<br><br>
                    <strong>Professional Path:</strong> ${selected.medical}
                `;
                resultBox.style.display = "block";
            }
        });
    }

    // ================= MEDICINES PAGE =================
    const medicinePrices = {
        "Sertraline": 250, "Fluoxetine": 300, "Escitalopram": 280,
        "Duloxetine": 350, "Buspirone": 200, "Bupropion": 400,
        "Paroxetine": 320, "Citalopram": 270, "Venlafaxine": 360,
        "Amitriptyline": 220, "Clonazepam": 180, "Alprazolam": 150,
        "Diazepam": 140, "Lorazepam": 160, "Mirtazapine": 300, "Trazodone": 280
    };

    const cards = document.querySelectorAll('.medicine-card');
    const orderDiv = document.getElementById('orderDetails');
    const medName = document.getElementById('medName');
    const medPrice = document.getElementById('medPrice');
    const deliveryDate = document.getElementById('deliveryDate');

    if (cards.length > 0) {
        cards.forEach(card => {
            card.addEventListener('click', () => {
                const name = card.querySelector('h3').textContent;
                const price = medicinePrices[name];

                medName.textContent = name;
                medPrice.textContent = "Price: ₹" + price;

                const today = new Date();
                const delivery = new Date(today);
                delivery.setDate(today.getDate() + 3);

                deliveryDate.textContent =
                    "Estimated Delivery: " + delivery.toDateString();

                orderDiv.style.display = 'block';
            });
        });
    }

});
const buyBtn = document.getElementById('buyNowBtn');
const orderMsg = document.getElementById('orderMsg');

if (buyBtn) {
    buyBtn.addEventListener('click', function() {
        const name = medName.textContent;
        const price = medPrice.textContent;
        const delivery = deliveryDate.textContent;

        orderMsg.innerHTML = `
            ✅ Order Placed Successfully!<br>
            🧾 ${name}<br>
            💰 ${price}<br>
            🚚 ${delivery}<br><br>
            💚 Thank you for your purchase!
        `;

        orderMsg.style.display = "block";
    });
}