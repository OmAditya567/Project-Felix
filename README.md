# MiniRedis
## How to run: Just compile through terminal and then run "nc localhost 6379".
## Commands: SET key value , GET key , DEL key , EXPIRE key time(in sec) , TTL(total time left) key .
## Design choices: Its bare-bones right now, will make it more functional in future.
## Limitations and future work
- Data is lost on restart → add append-only file persistence.
- One platform thread per client limits scaling → try virtual threads or Java NIO.
- Expired keys stay in memory until accessed → add a background cleanup task.
- Values can't contain spaces → support quoted strings in the parser.
- No authentication → add a password-based AUTH command.
- Only string values are supported → add lists and hashes.
