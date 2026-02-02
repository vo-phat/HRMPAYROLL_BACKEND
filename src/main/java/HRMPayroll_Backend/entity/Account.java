package HRMPayroll_Backend.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.sql.Timestamp;

@Entity
@FieldDefaults(level = AccessLevel.PRIVATE)
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "accounts")
public class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Integer id;

    @Column(name = "username")
    String userName;

    String password;

    @Enumerated(EnumType.STRING)
    Role role = Role.EMPLOYEE;

    @Column(name = "is_active")
    Boolean isActive = true;

    @Column(name = "created_at")
    Timestamp createdAt = new Timestamp(System.currentTimeMillis());

    public enum Role {
        ADMIN, HR, PAYROLL, EMPLOYEE
    }

}
