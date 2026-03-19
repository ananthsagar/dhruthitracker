document.addEventListener("DOMContentLoaded", function () {

    const today = new Date().toISOString().split('T')[0]; // YYYY-MM-DD

    let totalActivities = 0;
    let completedCount = 0;
    let completedActivities = [];

    // ===============================
    // Fetch Juices
    // ===============================
    async function fetchJuices() {
        const res = await fetch('/tracker/juices');
        const juices = await res.json();

        const juiceSelect = document.getElementById('juices');

        juices.forEach(j => {
            const option = document.createElement('option');
            option.value = j.id;
            option.text = `${j.juiceName} - ${j.ingredients}`;
            juiceSelect.appendChild(option);
        });
    }

    // ===============================
    // Fetch Shots
    // ===============================
    async function fetchShots() {
        const res = await fetch('/tracker/shots');
        const shots = await res.json();

        const shotSelect = document.getElementById('shots');

        shots.forEach(s => {
            const option = document.createElement('option');
            option.value = s.id;
            option.text = `${s.shotName} - ${s.ingredients}`;
            shotSelect.appendChild(option);
        });
    }

    // ===============================
    // Fetch Activities
    // ===============================
    async function fetchActivities() {

        const res = await fetch('/tracker/activities');
        const activities = await res.json();

        totalActivities = activities.length;

        const completedRes = await fetch(`/tracker/completed?date=${today}`);
        const completed = await completedRes.json();

        completedActivities = completed;

        const completedIds = completed.map(c => c.activityId);

        const container = document.getElementById('activities');
        container.innerHTML = "";

        activities.forEach(a => {

            const card = document.createElement('div');
            card.className = 'activity-card form-check';

            const checkbox = document.createElement('input');
            checkbox.type = 'checkbox';
            checkbox.className = 'form-check-input';
            checkbox.id = 'activity_' + a.id;

            checkbox.checked = completedIds.includes(a.id);
            checkbox.disabled = completedIds.includes(a.id);

            const label = document.createElement('label');
            label.className = 'form-check-label';
            label.htmlFor = 'activity_' + a.id;
            label.innerText = `${a.activityName} (${a.timeSlot})`;

            checkbox.addEventListener('change', async function () {

                if (this.checked) {

                    await fetch('/tracker/save', {
                        method: 'POST',
                        headers: {
                            'Content-Type': 'application/json'
                        },
                        body: JSON.stringify({
                            activityId: a.id,
                            completed: true,
                            date: today
                        })
                    });

                    this.disabled = true;

                    completedActivities.push({
                        activityId: a.id,
                        activityName: a.activityName,
                        timeSlot: a.timeSlot
                    });

                    completedCount++;

                    updateProgress();
                }
            });

            card.appendChild(checkbox);
            card.appendChild(label);

            container.appendChild(card);
        });

        completedCount = completedIds.length;

        updateProgress();
    }

    // ===============================
    // Progress Bar
    // ===============================
    function updateProgress() {

    const container = document.getElementById('progressBarContainer');
    const percentLabel = document.getElementById('progressPercent');

    container.innerHTML = "";

    const colors = [
        "bg-success",
        "bg-info",
        "bg-warning",
        "bg-danger",
        "bg-primary",
        "bg-secondary"
    ];

    const segmentWidth = 100 / totalActivities;

    for (let i = 0; i < completedCount; i++) {

        const bar = document.createElement("div");

        bar.className = `progress-bar ${colors[i % colors.length]}`;

        bar.style.width = segmentWidth + "%";

        container.appendChild(bar);
    }

    const percent = totalActivities === 0
        ? 0
        : Math.round((completedCount / totalActivities) * 100);

    percentLabel.innerText = percent + "%";
}

    // ===============================
    // Download PDF
    // ===============================
    const pdfBtn = document.getElementById("downloadPdfBtn");

    if (pdfBtn) {

        pdfBtn.addEventListener("click", async function () {

            const juiceSelect = document.getElementById('juices');
            const shotSelect = document.getElementById('shots');

            const selectedJuices = Array.from(juiceSelect.selectedOptions)
                .map(o => o.text);

            const selectedShots = Array.from(shotSelect.selectedOptions)
                .map(o => o.text);

            const data = {
                date: today,
                juices: selectedJuices,
                shots: selectedShots,
                activities: completedActivities
            };

            try {

                const response = await fetch("/tracker/pdf", {
                    method: "POST",
                    headers: {
                        "Content-Type": "application/json"
                    },
                    body: JSON.stringify(data)
                });

                const blob = await response.blob();

                const url = window.URL.createObjectURL(blob);

                const a = document.createElement("a");

                a.href = url;
                a.download = "daily-tracker.pdf";

                document.body.appendChild(a);

                a.click();

                a.remove();

            } catch (err) {

                console.error("Error downloading PDF:", err);

            }
        });
    }

    // ===============================
    // Initialize
    // ===============================
    fetchJuices();
    fetchShots();
    fetchActivities();

});
async function loadHistory() {

    const date = document.getElementById("historyDate").value;

    if (!date) {
        alert("Please select a date");
        return;
    }

    const res = await fetch(`/tracker/completed?date=${date}`);
    const completed = await res.json();

    const container = document.getElementById("activities");

    const checkboxes = container.querySelectorAll("input[type=checkbox]");

    checkboxes.forEach(cb => {
        cb.checked = false;
        cb.disabled = false;
    });

    completed.forEach(activity => {

        const checkbox = document.getElementById("activity_" + activity.activityId);

        if (checkbox) {
            checkbox.checked = true;
            checkbox.disabled = true;
        }

    });

}