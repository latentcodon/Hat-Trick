"""Exact dealer win probability under the dealer reroll rule, using rational arithmetic."""
from fractions import Fraction
rolls=[dealer-player for dealer in [1,2,4,5,6] for player in range(1,7)]
matrix=[]
for pos in range(1,12):
    row=[Fraction(0) for _ in range(12)]
    row[pos-1]=Fraction(len(rolls))
    for step in rolls:
        target=pos+step
        if target>=12: row[-1]+=1
        elif target>0: row[target-1]-=1
    matrix.append(row)
for i in range(11):
    pivot=matrix[i][i]
    matrix[i]=[x/pivot for x in matrix[i]]
    for j in range(11):
        if i==j: continue
        factor=matrix[j][i]
        matrix[j]=[x-factor*y for x,y in zip(matrix[j],matrix[i])]
p=[r[-1] for r in matrix]
for pos in range(1,12):
    assert 30*p[pos-1]==sum(1 if pos+s>=12 else 0 if pos+s<=0 else p[pos+s-1] for s in rolls)
print('Dealer win probability from center:', p[5], f'{float(p[5]):.7%}')
