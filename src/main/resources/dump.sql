
CREATE TABLE users(
    id UUID primary key,
    name VARCHAR(255),
    email VARCHAR(255),
    password VARCHAR(255),
    created_date TIMESTAMP default CURRENT_TIMESTAMP,
    updated_date TIMESTAMP default  CURRENT_TIMESTAMP
)

CREATE TABLE user_roles(
   user_id UUID NOT NULL,
    role VARCHAR(50) NOT NULL,
    CONSTRAINT fk_user_roles_user_id
        FOREIGN KEY(user_id) REFERENCES users(id) ON DELETE CASCADE,
   CONSTRAINT pk_user_roles
       PRIMARY KEY (user_id, role)
)

CREATE TABLE user_login_session(
    id UUID primary key,
    active_session_id VARCHAR(255) not null,
    user_id UUID not null,
    created_date TIMESTAMP default CURRENT_TIMESTAMP,
    updated_date TIMESTAMP default  CURRENT_TIMESTAMP,

    CONSTRAINT fk_login_session_user_id
        FOREIGN KEY(user_id) REFERENCES users(id)
)

alter table users add column user_type varchar(50) default  'CUSTOMER';

CREATE  TABLE company(
    id UUID primary key,
    admin_id UUID NOT NULL,
    support_email VARCHAR(255),
    name VARCHAR(255),
    created_date TIMESTAMP default CURRENT_TIMESTAMP,
    updated_date TIMESTAMP default  CURRENT_TIMESTAMP,
    CONSTRAINT fk_company_admin_id
        FOREIGN KEY(admin_id) REFERENCES users(id)
)



-- @Table(name = "company")
-- public class Company {
--     @Id
--     @GeneratedValue(strategy = GenerationType.UUID)
--     private UUID id;
--     @Column(name = "admin_id")
--     private UUID adminId;
--     @Column(name = "name")
--     private String name;
--     @Column(name = "support_email")
--     private String supportEmail;
--     @CreationTimestamp
-- @Column(name = "created_date")
--     private LocalDateTime createdDate;
--     @UpdateTimestamp
-- @Column(name = "updated_date")
--     private LocalDateTime updatedDate;
-- }


