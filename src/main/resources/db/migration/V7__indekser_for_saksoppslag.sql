create index if not exists idx_sa_status_15_sak
    on sa_status_15 (s01_personkey, s05_saksblokk, s10_saksnr, region);

create index if not exists idx_sa_sak_10_fnr
    on sa_sak_10 (f_nr);

create index if not exists idx_ba_person_01_personkey
    on ba_person_01 (b01_personkey);
