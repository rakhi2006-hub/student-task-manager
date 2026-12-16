function addTask() {
    let input = document.getElementById("taskInput");
    let task = input.value.trim();

    if (task === "") {
        alert("Please enter a task!");
        return;
    }

    fetch("/add?title=" + encodeURIComponent(task), {
        method: "POST"
    })
    .then(response => {
        if (response.ok) {
            input.value = "";
            loadTasks();
        } else {
            alert("Failed to add task.");
        }
    })
    .catch(error => console.error("Error:", error));
}

// Display all tasks
function loadTasks() {
fetch("/tasks")
.then(response => {
if (!response.ok) {
throw new Error("Failed to load tasks");
}

    return response.json();
})
.then(tasks => {

    let taskList = document.getElementById("taskList");
    taskList.innerHTML = "";

    // Calculate statistics
    let total = tasks.length;

    let completed = tasks.filter(
        task => task.completed
    ).length;

    let percentage = total === 0
        ? 0
        : Math.round((completed / total) * 100);

    // Update dashboard
    document.getElementById("totalTasks").textContent = total;

    document.getElementById("completedTasks").textContent = completed;

    document.getElementById("progressText").textContent =
        percentage + "%";

    document.getElementById("progressBar").style.width =
        percentage + "%";


    // Display tasks
    tasks.forEach(task => {

        let li = document.createElement("li");

        let title = document.createElement("span");
        title.textContent = task.title;

        if (task.completed) {
            title.style.textDecoration = "line-through";
            title.style.color = "#16a34a";
        }


        // Complete button
        let completeBtn = document.createElement("button");

        completeBtn.type = "button";

        completeBtn.textContent = task.completed
            ? "Completed"
            : "Complete";

        completeBtn.className = "complete-btn";

        completeBtn.disabled = task.completed;

        completeBtn.onclick = () => completeTask(task.id);


        // Delete button
        let deleteBtn = document.createElement("button");

        deleteBtn.type = "button";

        deleteBtn.textContent = "Delete";

        deleteBtn.className = "delete-btn";

        deleteBtn.onclick = () => deleteTask(task.id);


        // Add elements to task list
        li.appendChild(title);
        li.appendChild(completeBtn);
        li.appendChild(deleteBtn);

        taskList.appendChild(li);

    });

})
.catch(error => console.error("Error loading tasks:", error));

}

// Mark task as completed
function completeTask(id) {

fetch("/complete?id=" + id, {
    method: "POST"
})
.then(response => {

    if (response.ok) {
        loadTasks();
    } else {
        alert("Failed to complete task.");
    }

})
.catch(error => console.error(error));

}

// Delete a task
// Delete a task directly
function deleteTask(id) {

    fetch("/delete?id=" + id, {
        method: "DELETE"
    })
    .then(response => {
        if (response.ok) {
            loadTasks();
        } else {
            alert("Failed to delete task.");
        }
    })
    .catch(error => console.error(error));
}

// Load tasks when webpage opens
document.addEventListener("DOMContentLoaded", loadTasks);