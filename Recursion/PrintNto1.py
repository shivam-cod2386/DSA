class PrintNto1:
    def rec(self, n ):
        
        if n < 1:
            return
        print(n,  end = " ")
        self.rec(n-1)

    # BY BACKTRACKING
    def rec(self, n, i = 1):
        if i > n:
            return
        self.rec(n, i+1)
        print(i, end = " " )



obj = PrintNto1()
obj.rec(10)