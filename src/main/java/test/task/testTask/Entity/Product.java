package test.task.testTask.Entity;

import jakarta.persistence.*;
import lombok.*;
import test.task.testTask.models.StatusProduct;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "Product")
public class Product {
    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;
    private String description;
    private BigDecimal price;

    private String category;
    @Column(name = "date_added")
    private LocalDate dateAdded;
    @Enumerated(EnumType.STRING)
    private StatusProduct status;

    @Lob
    @Column(name = "img_data")
    private String  imgData;
}
