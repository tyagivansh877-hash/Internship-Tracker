import {test,expect} from '@playwright/test';
test('register, track, persist skills and isolate accounts',async({page})=>{
 const name='demo'+Date.now();const password='demo-password-123';
 await page.goto('/');
 await page.getByLabel('Username').fill(name);await page.getByLabel('Password').fill(password);await page.getByRole('button',{name:'Register'}).click();
 await expect(page.getByRole('heading',{name:'Add application'})).toBeVisible();
 await page.getByLabel('company',{exact:true}).fill('Example Labs');await page.getByLabel('role',{exact:true}).fill('Intern');await page.getByLabel('skills',{exact:true}).fill('Java, SQL');await page.getByRole('button',{name:'Save',exact:true}).click();
 await expect(page.getByText('Example Labs',{exact:true})).toBeVisible();
 await page.getByLabel('My skills (comma-separated)').fill('Java');await page.getByRole('button',{name:'Save skills'}).click();
 await expect(page.getByRole('button',{name:'Save skills'})).toBeEnabled();
 await page.getByRole('button',{name:'Sign out'}).click();
 await page.getByLabel('Username').fill(name);await page.getByLabel('Password').fill(password);await page.getByRole('button',{name:'Sign in',exact:true}).click();
 await expect(page.getByLabel('My skills (comma-separated)')).toHaveValue('Java');
 await expect(page.getByText('Example Labs',{exact:true})).toBeVisible();
 await page.getByRole('button',{name:'Sign out'}).click();
 await page.getByLabel('Username').fill(name+'other');await page.getByLabel('Password').fill(password);await page.getByRole('button',{name:'Register'}).click();
 await expect(page.getByRole('heading',{name:'Add application'})).toBeVisible();await expect(page.getByText('Example Labs',{exact:true})).toHaveCount(0);
});
