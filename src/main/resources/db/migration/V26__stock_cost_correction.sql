ALTER TABLE inventory_movement DROP CONSTRAINT ck_inventory_movement_delta_nonzero;
ALTER TABLE inventory_movement ADD CONSTRAINT ck_inventory_movement_delta_nonzero
    CHECK (quantity_delta <> 0 OR movement_type = 'STOCK_CORRECTION');
