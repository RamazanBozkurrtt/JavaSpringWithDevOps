
CREATE SEQUENCE personel_sequence START WITH 1 INCREMENT BY 1;

CREATE TABLE personel (
    id BIGINT PRIMARY KEY DEFAULT nextval('personel_sequence'),
    first_name VARCHAR(30) NOT NULL,
    last_name VARCHAR(30) NOT NULL,
    email VARCHAR(85) UNIQUE NOT NULL,
    department_id BIGINT NOT NULL,
    CONSTRAINT fk_personel_department FOREIGN KEY (department_id) REFERENCES department(id)
);
