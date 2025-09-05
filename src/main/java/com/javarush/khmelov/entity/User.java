package com.javarush.khmelov.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.Collection;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Builder
@AllArgsConstructor
@Table(name = "users")
@ToString(exclude = {"quests", "games"})

@NamedQueries({

        @NamedQuery(name = User.ALL_USERS,
                query = "select u from User u"),

        @NamedQuery(name = User.BETWEEN_MIN_AND_MAX_ID,
                query = "select u from User u where u.id>:minId and u.id<:maxId"),
})
public class User implements AbstractEntity {
    public static final String ALL_USERS = "nameOfAllUsersQuery";
    public static final String BETWEEN_MIN_AND_MAX_ID = "betweenMinAndMaxId";

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String login;

    private String password;

    @Enumerated(EnumType.STRING)
    private Role role;

    @Transient
    private final Collection<Quest> quests = new ArrayList<>();

    @Transient
    private final Collection<Game> games = new ArrayList<>();

    public String getImage() { //TODO move to DTO
        return "user-" + id;
    }


}
