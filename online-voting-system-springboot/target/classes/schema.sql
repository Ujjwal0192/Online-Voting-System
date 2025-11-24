DROP TABLE IF EXISTS voters;
DROP TABLE IF EXISTS candidates;

CREATE TABLE voters (
                        id BIGINT AUTO_INCREMENT PRIMARY KEY,
                        username VARCHAR(50) UNIQUE NOT NULL,
                        password VARCHAR(100) NOT NULL,
                        has_voted BOOLEAN DEFAULT FALSE
);

CREATE TABLE candidates (
                            id BIGINT AUTO_INCREMENT PRIMARY KEY,
                            name VARCHAR(100) NOT NULL,
                            party VARCHAR(100),
                            description VARCHAR(255),
                            vote_count INT DEFAULT 0
);
