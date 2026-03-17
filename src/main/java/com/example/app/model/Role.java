package com.example.app.model;

import javax.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "app_role")
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String keyName;

    private String label;
    private String color;
    private String bg;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "role_views", joinColumns = @JoinColumn(name = "role_id"))
    @Column(name = "view")
    private Set<String> views = new HashSet<>();

    @ManyToMany(mappedBy = "roles")
    private Set<User> users = new HashSet<>();

    public Role() {}

    public Role(String keyName, String label, String color, String bg, Set<String> views) {
        this.keyName = keyName;
        this.label = label;
        this.color = color;
        this.bg = bg;
        this.views = views;
    }

    // getters/setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getKeyName() { return keyName; }
    public void setKeyName(String keyName) { this.keyName = keyName; }
    public String getLabel() { return label; }
    public void setLabel(String label) { this.label = label; }
    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }
    public String getBg() { return bg; }
    public void setBg(String bg) { this.bg = bg; }
    public Set<String> getViews() { return views; }
    public void setViews(Set<String> views) { this.views = views; }
    public Set<User> getUsers() { return users; }
    public void setUsers(Set<User> users) { this.users = users; }
}