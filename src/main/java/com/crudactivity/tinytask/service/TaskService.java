package com.crudactivity.tinytask.service;

import com.crudactivity.tinytask.model.Task;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class TaskService {

    //Lista que almacena las tareas en memoria
    private final List<Task> tasks = new ArrayList<>();

    //Contador para generar IDs unicos
    private final AtomicLong idCounter = new AtomicLong();

    //Obtener todas las tareas
    public List<Task> getAllTasks() {
        return new ArrayList<>(tasks);
    }

    //Crear una nueva tarea
    public Task createTask(Task task){
        //Asignar ID unico
        task.setId(idCounter.getAndIncrement());

        //Si done es null,establecer false por defecto
        if(task.getDone() == null){
            task.setDone(false);
        }

        //Agregar a la lista
        tasks.add(task);

        return task;
    }

    //Buscar una tarea por ID
    public Task getTaskById(Long id){
        return tasks.stream()
                .filter(task -> task.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    //Alternar el estado de una tarea (done:true <-> false)
    public Task toggleTask(Long id){
        Task task = getTaskById(id);
        if(task == null){
            return null;//Tarea no encontrada
        }
        //Cambiar el estado
        task.setDone(!task.getDone());
        return task;
    }

    //Eliminar una tarea
    public boolean deleteTask(Long id){
        Task task = getTaskById(id);
        if(task == null){
            return false;//Tarea no encontrada
        }
        tasks.remove(task);
        return true;
    }


}
