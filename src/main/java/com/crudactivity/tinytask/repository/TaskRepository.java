package com.crudactivity.tinytask.repository;

import com.crudactivity.tinytask.model.Task;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Repository para gestionar tareas en memoria.
 * Esta clase maneja el almacenamiento y recuperación de datos (patrón Repository).
 */
@Repository
public class TaskRepository {

    // Lista que almacena las tareas en memoria
    private final List<Task> tasks = new ArrayList<>();

    // Contador para generar IDs únicos
    private final AtomicLong idCounter = new AtomicLong();

    /**
     * Guarda una nueva tarea en memoria
     * @param task La tarea a guardar
     * @return La tarea guardada con su ID asignado
     */
    public Task save(Task task) {
        // Asignar ID único
        task.setId(idCounter.getAndIncrement());

        // Si done es null, establecer false por defecto
        if (task.getDone() == null) {
            task.setDone(false);
        }

        // Agregar a la lista
        tasks.add(task);
        return task;
    }

    /**
     * Busca una tarea por su ID
     * @param id El ID de la tarea
     * @return Optional con la tarea si existe, Optional.empty() si no
     */
    public Optional<Task> findById(Long id) {
        return tasks.stream()
                .filter(task -> task.getId().equals(id))
                .findFirst();
    }

    /**
     * Obtiene todas las tareas
     * @return Lista con todas las tareas
     */
    public List<Task> findAll() {
        return new ArrayList<>(tasks);
    }

    /**
     * Actualiza una tarea existente
     * @param task La tarea con los datos actualizados
     * @return La tarea actualizada, o null si no existe
     */
    public Task update(Task task) {
        Optional<Task> existingTask = findById(task.getId());
        if (existingTask.isPresent()) {
            Task taskToUpdate = existingTask.get();
            taskToUpdate.setTitle(task.getTitle());
            taskToUpdate.setDone(task.getDone());
            return taskToUpdate;
        }
        return null;
    }

    /**
     * Elimina una tarea por su ID
     * @param id El ID de la tarea a eliminar
     * @return true si se eliminó, false si no existía
     */
    public boolean deleteById(Long id) {
        return tasks.removeIf(task -> task.getId().equals(id));
    }

    /**
     * Verifica si existe una tarea con el ID dado
     * @param id El ID a verificar
     * @return true si existe, false si no
     */
    public boolean existsById(Long id) {
        return tasks.stream().anyMatch(task -> task.getId().equals(id));
    }

    /**
     * Cuenta el número total de tareas
     * @return El número de tareas
     */
    public long count() {
        return tasks.size();
    }

    /**
     * Elimina todas las tareas (útil para pruebas)
     */
    public void deleteAll() {
        tasks.clear();
    }
}