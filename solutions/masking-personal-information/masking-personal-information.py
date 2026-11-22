class Solution:
    def maskPII(self, s: str) -> str:
        if '@' in s:
            name, domain = s.lower().split('@')
            return f"{name[0]}*****{name[-1]}@{domain}"
        else:
            digits = [c for c in s if c.isdigit()]
            local_suffix = "".join(digits[-4:])
            country_len = len(digits) - 10
            
            if country_len == 0:
                return f"***-***-{local_suffix}"
            else:
                return f"+{'*' * country_len}-***-***-{local_suffix}"