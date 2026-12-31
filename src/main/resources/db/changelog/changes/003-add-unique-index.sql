CREATE UNIQUE INDEX uq_categories_specialization_name
    ON categories (specialization_id, name);