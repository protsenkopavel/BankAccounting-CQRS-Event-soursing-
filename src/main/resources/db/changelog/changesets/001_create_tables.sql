create table accounts
(
    id      varchar(36) primary key,
    number  varchar not null unique,
    balance numeric not null default 0
);

create table clients
(
    id         varchar(36) primary key,
    name       varchar     not null,
    username   varchar     not null,
    password   varchar     not null,
    account_id varchar(36) not null,
    constraint client_accounts foreign key (account_id) references accounts (id)
);

create table cards
(
    client_id varchar(36) not null,
    card_id   varchar(36) not null,
    constraint clients_cards_cards foreign key (card_id) references cards (card_id)
);

create table client_cards
(
    client_id varchar(36) not null,
    card_id   varchar(36) not null,
    constraint clients_cards_unique unique (card_id, client_id),
    constraint clients_cards_clients foreign key (client_id) references clients (id),
    constraint clients_cards_cards foreign key (card_id) references cards (id)
);

create table transactions
(
    id      varchar(36) not null,
    from_id varchar(36) not null,
    to_id   varchar(36) not null,
    amount  numeric     not null,
    constraint transactions_card_from foreign key (from_id) references cards (id),
    constraint transactions_card_to foreign key (to_id) references cards (id)
);

create table cards_transactions
(
    card_id        varchar(36) not null,
    transaction_id varchar(36) not null,
    constraint cards_transactions_unique unique (card_id, transaction_id),
    constraint cards_transactions_cards foreign key (card_id) references cards (id),
    constraint cards_transactions_transactions foreign key (transaction_id) references transactions (id),
);