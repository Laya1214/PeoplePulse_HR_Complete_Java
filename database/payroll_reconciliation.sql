-- Payroll math tolerance <= 0.01
SELECT emp_code,net_pay,(base_salary+bonus-tax) AS expected_net FROM fact_payroll WHERE ABS((base_salary+bonus-tax)-net_pay)>0.01;
-- Duplicate employee keys
SELECT emp_code,COUNT(*) FROM dim_employee GROUP BY emp_code HAVING COUNT(*)>1;
-- Orphan payroll rows
SELECT f.emp_code FROM fact_payroll f LEFT JOIN dim_employee d ON d.emp_code=f.emp_code WHERE d.emp_code IS NULL;
-- Salary jumps above 300%
SELECT emp_code,pct_change_mom FROM fact_payroll WHERE pct_change_mom>3.00;
