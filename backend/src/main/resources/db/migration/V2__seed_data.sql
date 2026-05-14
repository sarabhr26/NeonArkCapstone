INSERT INTO habitats (name, zone, capacity)
VALUES
    ('Deep Canopy', 'Sector-3', 10),
    ('Axiom Vault', 'Zone-1', 5);

INSERT INTO app_users (full_name, email, active)
VALUES
    ('Admin User', 'admin@neonark.local', TRUE);

INSERT INTO creatures (name, habitat_id, status, removed_at)
VALUES
    (
        'Nyx',
        (SELECT id FROM habitats WHERE name = 'Deep Canopy'),
        'ACTIVE',
        NULL
    ),
    (
        'Orellian Mote',
        (SELECT id FROM habitats WHERE name = 'Axiom Vault'),
        'INTAKE',
        NULL
    );

INSERT INTO observations (creature_id, author_id, note)
VALUES
    (
        (SELECT id FROM creatures WHERE name = 'Nyx'),
        (SELECT id FROM app_users WHERE email = 'admin@neonark.local'),
        'Creature appears calm and active.'
    ),
    (
        (SELECT id FROM creatures WHERE name = 'Nyx'),
        (SELECT id FROM app_users WHERE email = 'admin@neonark.local'),
        'Feeding behavior normal.'
    ),
    (
        (SELECT id FROM creatures WHERE name = 'Orellian Mote'),
        (SELECT id FROM app_users WHERE email = 'admin@neonark.local'),
        'Creature is under intake observation.'
    );