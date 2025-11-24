INSERT INTO voters (username, password, has_voted) VALUES ('admin', 'admin', FALSE);
INSERT INTO voters (username, password, has_voted) VALUES ('alice', 'password', FALSE);
INSERT INTO voters (username, password, has_voted) VALUES ('bob', 'password', FALSE);

INSERT INTO candidates (name, party, description, vote_count)
VALUES ('Candidate A', 'Party X', 'Focused on education and jobs', 0);

INSERT INTO candidates (name, party, description, vote_count)
VALUES ('Candidate B', 'Party Y', 'Focused on infrastructure and transport', 0);

INSERT INTO candidates (name, party, description, vote_count)
VALUES ('Candidate C', 'Party Z', 'Focused on healthcare and environment', 0);
