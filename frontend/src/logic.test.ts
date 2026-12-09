import{test,expect}from'vitest';import{blank,match,score,csv,metrics}from'./logic';
test('deduplicated skill match',()=>expect(match('Java, SQL, java','JAVA')).toEqual({missing:['sql'],percent:50}));
test('unknown requirements',()=>expect(match('','java').percent).toBeNull());
test('fee overrides score',()=>expect(score({...blank,fee:true,skills:'java'},'java','2026-01-01')).toBe(0));
test('expired deadline penalty',()=>expect(score({...blank,skills:'java',deadline:'2025-01-01'},'java','2026-01-01')).toBe(60));
test('csv formula protection',()=>expect(csv('=1+1')).toBe('"\'=1+1"'));
test('empty metrics',()=>expect(metrics([]).positiveRate).toBe(0));
