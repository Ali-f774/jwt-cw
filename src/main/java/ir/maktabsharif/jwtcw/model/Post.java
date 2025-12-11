package ir.maktabsharif.jwtcw.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Post {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String title;

    private String content;

    @ManyToOne
    private User user;

    private Boolean published;

    private Date createdDate;

    private Date updatedDate;


    @PrePersist
    private void setCreatedDate(){
        createdDate = new Date();
    }

    @PreUpdate
    private void setUpdatedDate(){
        updatedDate = new Date();
    }
}
