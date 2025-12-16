1. Vault (abstract)

Attributes:

passwords: Map<String, PasswordEntry>

vaultFile: String

Methods:

addEntry(entry: PasswordEntry)

retrieveEntry(name: String): PasswordEntry

deleteEntry(name: String)

exportVault(fileName: String)

loadVault()

saveVault()

2. SimpleVault (extends Vault)

Methods:

addEntry()

retrieveEntry()

deleteEntry()

exportVault()

3. PasswordEntry

Attributes:

username: String

password: String

url: String

notes: String

Methods:

toString()

serialize()

deserialize()

4. Cipher (interface)

Methods:

encrypt(data: String, key: String): String

decrypt(data: String, key: String): String

5. XorCipher (implements Cipher)

Methods:

encrypt(data: String, key: String): String

decrypt(data: String, key: String): String

6. AESCipher (implements Cipher)

Methods:

encrypt(data: String, key: String): String

decrypt(data: String, key: String): String

7. PasswordValidator

Methods:

validate(password: String)

Exceptions:

WeakPasswordException

8. PolicyManager

Attributes:

policyFile: String

Methods:

loadPolicies()

checkPasswordPolicy(password: String): Boolean

9. EntropyCalculator

Methods:

calculateEntropy(password: String): double

10. AuditLogger

Attributes:

logFile: String

Methods:

log(action: String, status: String)

11. Exceptions

AuthFailedException (extends Exception)

WeakPasswordException (extends Exception)

12. Main

Methods:

main(args: String[])

showMenu()

handleUserInput()

Relationships & Patterns

SimpleVault extends Vault

XorCipher, AESCipher implement Cipher (Strategy Pattern)

Vault uses Cipher (composition, encryption strategy)

Vault uses AuditLogger (composition)

PasswordValidator throws WeakPasswordException

Main uses Vault, PasswordValidator, PolicyManager

PolicyManager reads from policies.cfg

Vault reads/writes vault.dat

Collections: Vault stores Map<String, PasswordEntry>