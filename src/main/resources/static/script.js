// URL base de tu API
const API_BASE_URL = 'http://localhost:8080/api/tasks';

// Referencias a elementos del DOM
const taskForm = document.getElementById('taskForm');
const taskInput = document.getElementById('taskInput');
const tasksList = document.getElementById('tasksList');
const refreshBtn = document.getElementById('refreshBtn');
const errorMessage = document.getElementById('errorMessage');
const errorText = document.getElementById('errorText');
const loadingIndicator = document.getElementById('loadingIndicator');
const emptyState = document.getElementById('emptyState');

// Contadores
const totalCount = document.getElementById('totalCount');
const pendingCount = document.getElementById('pendingCount');
const completedCount = document.getElementById('completedCount');

// Array para guardar las tareas
let tasks = [];

// ========================================
// FUNCIONES PRINCIPALES
// ========================================

// Cargar todas las tareas al iniciar
async function loadTasks() {
    showLoading(true);
    hideError();

    try {
        const response = await fetch(API_BASE_URL);

        if (!response.ok) {
            throw new Error('No se pudieron cargar las tareas');
        }

        tasks = await response.json();
        renderTasks();
        updateStats();

    } catch (error) {
        showError(error.message);
        console.error('Error:', error);
    } finally {
        showLoading(false);
    }
}

// Crear una nueva tarea
async function createTask(title) {
    hideError();

    try {
        const response = await fetch(API_BASE_URL, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
            },
            body: JSON.stringify({
                title: title,
                done: false
            }),
        });

        if (!response.ok) {
            throw new Error('No se pudo crear la tarea');
        }

        const newTask = await response.json();
        tasks.push(newTask);
        renderTasks();
        updateStats();
        taskInput.value = '';

    } catch (error) {
        showError(error.message);
        console.error('Error:', error);
    }
}

// Alternar el estado de una tarea (completada/pendiente)
async function toggleTask(taskId) {
    hideError();

    try {
        const response = await fetch(`${API_BASE_URL}/${taskId}/toggle`, {
            method: 'PUT',
        });

        if (!response.ok) {
            throw new Error('No se pudo actualizar la tarea');
        }

        const updatedTask = await response.json();

        // Actualizar la tarea en el array local
        tasks = tasks.map(task =>
            task.id === taskId ? updatedTask : task
        );

        renderTasks();
        updateStats();

    } catch (error) {
        showError(error.message);
        console.error('Error:', error);
    }
}

// Eliminar una tarea
async function deleteTask(taskId) {
    if (!confirm('¿Estás seguro de que quieres eliminar esta tarea?')) {
        return;
    }

    hideError();

    try {
        const response = await fetch(`${API_BASE_URL}/${taskId}`, {
            method: 'DELETE',
        });

        if (!response.ok) {
            throw new Error('No se pudo eliminar la tarea');
        }

        // Eliminar la tarea del array local
        tasks = tasks.filter(task => task.id !== taskId);
        renderTasks();
        updateStats();

    } catch (error) {
        showError(error.message);
        console.error('Error:', error);
    }
}

// ========================================
// FUNCIONES DE INTERFAZ
// ========================================

// Mostrar las tareas en la página
function renderTasks() {
    // Limpiar la lista
    tasksList.innerHTML = '';

    // Si no hay tareas, mostrar mensaje
    if (tasks.length === 0) {
        emptyState.style.display = 'block';
        return;
    }

    emptyState.style.display = 'none';

    // Crear un elemento para cada tarea
    tasks.forEach(task => {
        const taskItem = createTaskElement(task);
        tasksList.appendChild(taskItem);
    });
}

// Crear el elemento HTML de una tarea
function createTaskElement(task) {
    const div = document.createElement('div');
    div.className = 'task-item';
    div.innerHTML = `
        <button class="btn-toggle" onclick="toggleTask(${task.id})">
            ${task.done ? '✅' : '⭕'}
        </button>
        <span class="task-title ${task.done ? 'completed' : ''}">
            ${task.title}
        </span>
        <span class="task-badge ${task.done ? 'completed' : 'pending'}">
            ${task.done ? 'Completada' : 'Pendiente'}
        </span>
        <button class="btn-delete" onclick="deleteTask(${task.id})">
            🗑️
        </button>
    `;
    return div;
}

// Actualizar las estadísticas
function updateStats() {
    const total = tasks.length;
    const completed = tasks.filter(task => task.done).length;
    const pending = total - completed;

    totalCount.textContent = total;
    pendingCount.textContent = pending;
    completedCount.textContent = completed;
}

// Mostrar/ocultar indicador de carga
function showLoading(show) {
    loadingIndicator.style.display = show ? 'block' : 'none';
}

// Mostrar mensaje de error
function showError(message) {
    errorText.textContent = message;
    errorMessage.style.display = 'block';
}

// Ocultar mensaje de error
function hideError() {
    errorMessage.style.display = 'none';
}

// ========================================
// EVENT LISTENERS
// ========================================

// Enviar formulario para crear tarea
taskForm.addEventListener('submit', (e) => {
    e.preventDefault();
    const title = taskInput.value.trim();

    if (title) {
        createTask(title);
    }
});

// Botón de refrescar
refreshBtn.addEventListener('click', () => {
    refreshBtn.classList.add('spinning');
    loadTasks().finally(() => {
        setTimeout(() => {
            refreshBtn.classList.remove('spinning');
        }, 500);
    });
});

// ========================================
// INICIALIZAR LA APLICACIÓN
// ========================================

// Cargar las tareas cuando se carga la página
document.addEventListener('DOMContentLoaded', () => {
    console.log('🚀 TinkTask Manager iniciado');
    console.log('📡 Conectando a:', API_BASE_URL);
    loadTasks();
});