
create database estacionamento;
set sql_safe_updates = 0;
use estacionamento;

create table Plate (
idPlate int not null primary key auto_increment 
,NameP varchar(7) not null
,EntryHour datetime
,LeftHour datetime
,Valuer decimal(10,2)
);

alter table Plate 
modify EntryHour DATETIME;

alter table Plate
modify LeftHour DATETIME;

SELECT 
	idPlate
	, NameP
    , EntryHour
    , LeftHour
    , TEMPO AS TEMPO_TOTAL
    , CASE WHEN TEMPO < 15 THEN 0 ELSE TEMPO END AS TEMPO_CARENCIA
    , CASE WHEN TEMPO < 15 THEN 0 ELSE TEMPO END * VALOR_MINUTO AS VALOR_PAGAR
FROM (
select
	idPlate
	, NameP
    , EntryHour
    , LeftHour
    , (second(timediff(LeftHour, EntryHour)) / 60)
    + (minute(timediff(LeftHour, EntryHour)))
	+ (HOUR(timediff(LeftHour, EntryHour)) * 60) AS TEMPO
    , 20 / 60 AS VALOR_MINUTO
from 
	plate
) X;	

select 
	count(*) AS total
    FROM plate
    WHERE LeftHour is NULL;


