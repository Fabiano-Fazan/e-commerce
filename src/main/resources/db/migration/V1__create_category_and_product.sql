create table category (
    id uuid primary key default gen_random_uuid(),
    name varchar(100) not null unique,
    description varchar(200) not null,
    created_at timestamptz not null default now(),
    updated_at timestamptz not null default now()
);

create table product (
    id uuid primary key default gen_random_uuid(),
    name varchar(300) not null,
    price numeric (10,2) not null,
    cost_price numeric (10,2) not null,
    quantity integer not null default 0,
    category_id uuid not null references category(id),
    created_at timestamptz not null default now(),
    updated_at timestamptz not null default now()
);

create index idx_product_category_id on product(category_id);