#Run "pip install yfinance" in a terminal

import yfinance as yf
name = ["GOOGL", "CAT", "AM", "GME", "CBRL", "MO7A.F", "POOL", "MCD", "ZC=F", "WIT30946-USD"]
bean = 0

for b in range(0,10):
    
    stock = yf.Ticker(name[bean])
    current_price = stock.history(period="1d")["Close"][0]  
    info = stock.info

    print()
    print(info["longName"])
    print(info["website"])
    print(name[bean] + " Current Price:", current_price)
    print()
    
    bean = bean + 1
