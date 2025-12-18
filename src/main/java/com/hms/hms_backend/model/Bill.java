package com.hms.hms_backend.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Bill {

    public enum BillStatus {
        UNPAID,
        PAID
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "appointment_id")
    @JsonIgnoreProperties({"patient", "doctor"})
    private Appointment appointment;

    @ManyToOne
    @JoinColumn(name = "patient_id")
    @JsonIgnoreProperties({"user"})
    private Patient patient;

    private Double consultationFee;
    private Double testCharges;

    @Enumerated(EnumType.STRING)
    private BillStatus status = BillStatus.UNPAID;
}
