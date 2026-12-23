create table stock(
    id uuid primary key default gen_random_uuid(),
    product_id uuid not null unique references product(id),
    quantity integer not null default 0,
    created_at timestamptz not null default now(),
    updated_at timestamptz not null default now()
);

create table stock_movement(
    id uuid primary key default gen_random_uuid(),
    product_id uuid not null references product(id),
    quantity integer not null default 0,
    cost_price numeric (10,2),
    price numeric (10,2),
    type varchar(20) not null,
    origin varchar(20) not null,
    created_at timestamptz not null default now()
);