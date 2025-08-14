db.createUser({
    user: "moto",
    pwd: "2003",
    roles: [
        {
            role: "readWrite",
            db: "product-db"
        }
    ]
});
