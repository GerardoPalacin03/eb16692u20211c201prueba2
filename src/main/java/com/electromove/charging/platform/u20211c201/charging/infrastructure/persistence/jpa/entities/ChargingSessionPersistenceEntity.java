package com.electromove.charging.platform.u20211c201.charging.infrastructure.persistence.jpa.entities;

import com.electromove.charging.platform.u20211c201.charging.domain.model.valueobjects.SessionStatus;
import com.electromove.charging.platform.u20211c201.shared.domain.model.valueobjects.EnergyUnit;
import com.electromove.charging.platform.u20211c201.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * JPA persistence entity for charging sessions.
 *
 * <p>The station is referenced only by its identifier because stations and sessions are independent aggregates.
 * The audit columns {@code created_at} and {@code updated_at} are inherited from
 * {@link AuditableAbstractPersistenceEntity}.</p>
 *
 * @author Palacin Lazo Gerardo Valentin
 */
@Entity
@Table(name = "charging_sessions")
@Getter
@Setter
@NoArgsConstructor
public class ChargingSessionPersistenceEntity extends AuditableAbstractPersistenceEntity {

    @Column(name = "station_id", nullable = false)
    private Long stationId;

    @Column(name = "vehicle_plate", nullable = false, length = 6)
    private String vehiclePlate;

    @Column(name = "requested_energy_amount", nullable = false, precision = 15, scale = 2)
    private BigDecimal requestedEnergyAmount;

    @Enumerated(EnumType.STRING)
    @Column(name = "requested_energy_unit", nullable = false, length = 3)
    private EnergyUnit requestedEnergyUnit;

    @Enumerated(EnumType.STRING)
    @Column(name = "session_status", nullable = false, length = 20)
    private SessionStatus sessionStatus;

    @Column(name = "requested_at", nullable = false)
    private LocalDateTime requestedAt;
}
