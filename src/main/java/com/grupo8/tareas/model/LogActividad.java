package com.grupo8.tareas.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbBean;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbPartitionKey;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbSortKey;

import java.time.Instant;

@DynamoDbBean
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LogActividad {

    private String id;
    private Long tareaId;
    private String accion;
    private String descripcion;
    private String timestamp;

    @DynamoDbPartitionKey
    public String getId() {
        return id;
    }

    @DynamoDbSortKey
    public String getTimestamp() {
        return timestamp;
    }

    public static LogActividad crear(Long tareaId, String accion, String descripcion) {
        LogActividad log = new LogActividad();
        log.setId(java.util.UUID.randomUUID().toString());
        log.setTareaId(tareaId);
        log.setAccion(accion);
        log.setDescripcion(descripcion);
        log.setTimestamp(Instant.now().toString());
        return log;
    }
}