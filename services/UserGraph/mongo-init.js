db.createUser({
    user: "mugen",
    pwd: "2004",
    roles: [
        {
            role: "readWrite",
            db: "graph-db"
        }
    ]
});
