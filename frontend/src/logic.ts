export const stages=['SAVED','APPLIED','SHORTLISTED','INTERVIEW','OFFER','REJECTED'] as const;
export type Stage=typeof stages[number];
export type Input={company:string;role:string;status:Stage;deadline:string|null;interview:string|null;followup:string|null;skills:string;resume:string;fee:boolean;source:string};
export type Entry=Input&{id:number};
export const blank:Input={company:'',role:'',status:'SAVED',deadline:null,interview:null,followup:null,skills:'',resume:'',fee:false,source:''};
export function tokens(s:string){return [...new Set(s.toLowerCase().split(',').map(x=>x.trim()).filter(Boolean))]}
export function match(required:string,owned:string){const req=tokens(required),have=tokens(owned),missing=req.filter(x=>!have.includes(x));return {missing,percent:req.length?Math.round(100*(req.length-missing.length)/req.length):null}}
export function score(e:Input,owned:string,today:string){const m=match(e.skills,owned);return e.fee?0:Math.max(0,Math.min(100,(m.percent??0)-(e.deadline&&e.deadline<today?40:0)))}
export function csv(s:string){return '"'+(/^[\s]*[=+@-]|^[\t\r\n]/.test(s)?"'"+s:s).replaceAll('"','""')+'"'}
export function metrics(rows:Entry[]){const applied=rows.filter(e=>e.status!=='SAVED').length;const offers=rows.filter(e=>e.status==='OFFER').length;const positive=rows.filter(e=>['SHORTLISTED','INTERVIEW','OFFER'].includes(e.status)).length;return {applied,offers,positiveRate:applied?Math.round(positive/applied*100):0}}
