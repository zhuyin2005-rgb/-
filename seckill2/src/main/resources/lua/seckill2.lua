local StockKey = KEYS[1]
local OrderUserKey = KEYS[2]

local voucherId = ARGV[1]
local userId = ARGV[2]
local orderId = ARGV[3]

local stock = tonumber(redis.call('get', StockKey))
if stock == nil or stock <= 0 then
    return 0
end

local hasOrdered = redis.call('sismember',OrderUserKey,userId)
if hasOrdered == 1 then
    return 1
end

redis.call('decr',StockKey)

redis.call('sadd',OrderUserKey,userId)

redis.call('xadd','stream.orders', '*', 'voucherId',voucherId,'userId',userId,'orderId',orderId)

return 2