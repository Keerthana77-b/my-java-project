// Test message
alert("VAZHITHUNAI JavaScript is connected!");

// Change page
function showPage(pageId) {
    document.querySelectorAll(".page").forEach(function(page) {
        page.style.display = "none";
    });

    document.getElementById(pageId).style.display = "block";
}

// Select purpose
function selectPurpose(purpose) {
    document.getElementById("selectedPurpose").innerText = purpose;
}

// Select travel type
function selectTravel(type) {
    document.getElementById("selectedTravel").innerText = type;
}

// Find matches
function findMatches() {
    document.getElementById("matches").innerHTML =
        "<h3>✨ Recommended Matches</h3>" +
        "<p>👩 Anu — 95% Match</p>" +
        "<p>👩 Priya — 91% Match</p>" +
        "<p>👨 Arun — 88% Match</p>";
}

// Generate journey
function generateJourney() {
    let destination = document.getElementById("destination").value;

    if (destination === "") {
        alert("Please enter a destination.");
        return;
    }

    document.getElementById("journeyResult").innerHTML =
        "<h3>✨ Journey Created!</h3>" +
        "<p>📍 Destination: " + destination + "</p>" +
        "<p>✈️ Flight | 🚕 Cab | 🏨 Stay | 🧭 Guide</p>";
}

// SOS
function activateSOS() {
    alert("🚨 SOS ACTIVATED!\n\nTrusted contacts have been alerted.");
}