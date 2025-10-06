package com.grupo8.tareas.repository;

import com.grupo8.tareas.model.LogActividad;
import org.springframework.stereotype.Repository;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbEnhancedClient;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbTable;
import software.amazon.awssdk.enhanced.dynamodb.TableSchema;
import software.amazon.awssdk.services.dynamodb.model.ResourceNotFoundException;

import java.util.ArrayList;
import java.util.List;

@Repository
public class LogActividadRepository {

    private final DynamoDbTable<LogActividad> table;

    public LogActividadRepository(DynamoDbEnhancedClient enhancedClient) {
        this.table = enhancedClient.table("LogsActividad", TableSchema.fromBean(LogActividad.class));
    }

    public void guardar(LogActividad log) {
        try {
            table.putItem(log);
        } catch (ResourceNotFoundException e) {
            // La tabla no existe, puedes manejar esto según necesites
            System.err.println("Tabla LogsActividad no existe en DynamoDB");
        } catch (Exception e) {
            System.err.println("Error guardando log: " + e.getMessage());
        }
    }

    public List<LogActividad> obtenerTodos() {
        try {
            List<LogActividad> logs = new ArrayList<>();
            table.scan().items().forEach(logs::add);
            return logs;
        } catch (Exception e) {
            System.err.println("Error obteniendo logs: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}