package com.dilopay.Backend.model;

import jakarta.persistence.*;

import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Entity
@Table(name = "Ordenes")
@EntityListeners(AuditingEntityListener.class)
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@ToString
public class Ordenes{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer referenciaId;
    private  Float monto;
    private String moneda;
    private String destinatario;
    private String descripcion;
    private String estado;

    @CreatedDate
    @Column(updatable = false)
    private LocalDateTime fechaCreado;

    @LastModifiedDate
    private LocalDateTime fechaActualizado;
}

