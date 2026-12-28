#ifndef MANAGER_SIGN_H
#define MANAGER_SIGN_H

// Private manager (Flowers) — only this key is trusted by the kernel.
#define EXPECTED_SIZE_FLOWERS 0x01eb
#define EXPECTED_HASH_FLOWERS "7898f80bd7f0c2cfd3c4d7fed1b5896eea9e5157ea6f5be5924afca258e2fabe"

typedef struct {
    unsigned size;
    const char *sha256;
} apk_sign_key_t;

#endif /* MANAGER_SIGN_H */
