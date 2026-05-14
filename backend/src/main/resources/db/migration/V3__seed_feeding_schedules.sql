INSERT INTO feeding_schedules (
    creature_id,
    feeding_time,
    food,
    instructions,
    active
)
VALUES
    (
        (SELECT id FROM creatures WHERE name = 'Nyx'),
        '08:00',
        'Moonleaf pellets',
        'Feed slowly and observe behavior.',
        TRUE
    ),
    (
        (SELECT id FROM creatures WHERE name = 'Orellian Mote'),
        '14:30',
        'Aether nectar',
        'Use intake feeding protocol.',
        TRUE
    );