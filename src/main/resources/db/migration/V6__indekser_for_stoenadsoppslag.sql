create index if not exists idx_ba_utbetaling_30_stoenad
    on ba_utbetaling_30 (b01_personkey, b30_start_utbet_mnd_seq, b30_vfom_seq, b30_utbet_type);

create index if not exists idx_sa_sak_10_stoenad
    on sa_sak_10 (s01_personkey, s05_saksblokk, s10_saksnr, region);
