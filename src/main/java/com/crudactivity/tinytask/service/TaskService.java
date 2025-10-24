package com.crudactivity.tinytask.service;

import com.crudactivity.tinytask.model.Task;
import com.crudactivity.tinytask.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service para la lógica de negocio de tareas.
 * Esta capa se comunica con el Repository para acceder a los datos.
 */
@Service
public class TaskService {

    @Autowired
    private TaskRepository taskRepository;

    /**
     * Obtiene todas las tareas
     * @return Lista con todas las tareas
     */
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    /**
     * Crea una nueva tarea
     * @param task La tarea a crear
     * @return La tarea creada con su ID asignado
     */
    public Task createTask(Task task) {
        // Validación: el título no puede estar vacío
        if (task.getTitle() == null || task.getTitle().trim().isEmpty()) {
            throw new IllegalArgumentException("El título de la tarea no puede estar vacío");
        }

        return taskRepository.save(task);
    }

    /**
     * Busca una tarea por ID
     * @param id El ID de la tarea
     * @return La tarea encontrada, o null si no existe
     */
    public Task getTaskById(Long id) {
        return taskRepository.findById(id).orElse(null);
    }

    /**
     * Alterna el estado de una tarea (done: true <-> false)
     * @param id El ID de la tarea
     * @return La tarea actualizada, o null si no existe
     */
    public Task toggleTask(Long id) {
        Task task = getTaskById(id);
        if (task == null) {
            return null; // Tarea no encontrada
        }

        // Cambiar el estado
        task.setDone(!task.getDone());

        // Actualizar en el repository
        return taskRepository.update(task);
    }

    /**
     * Elimina una tarea
     * @param id El ID de la tarea a eliminar
     * @return true si se eliminó, false si no existía
     */
    public boolean deleteTask(Long id) {
        if (!taskRepository.existsById(id)) {
            return false; // Tarea no encontrada
        }
        return taskRepository.deleteById(id);
    }

    /**
     * Cuenta el número total de tareas
     * @return El número de tareas
     */
    public long countTasks() {
        return taskRepository.count();
    }
}