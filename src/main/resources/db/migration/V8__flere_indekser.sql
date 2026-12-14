CREATE INDEX IF NOT EXISTS idx_ba_person_01_fnr
    ON ba_person_01 (f_nr);

CREATE INDEX IF NOT EXISTS idx_ba_stoenad_20_person_region
    ON ba_stoenad_20 (b01_personkey, region);

CREATE INDEX IF NOT EXISTS idx_ba_barn_10_personkey
    ON ba_barn_10 (b01_personkey);