package com.crudactivity.tinytask.service;


import com.crudactivity.tinytask.repository.TaskRepository;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class TaskServiceTest {

    @Mock // ← Crea un "doble" del Repository
    private TaskRepository taskRepository;

    @InjectMocks // ← Inyecta el mock en el Service
    private TaskService taskService;


}
